package xyz.avi.scripttracks.types;

public interface IModalController<T> {
    public void setModalItem(T item);
    public T getModalItem();
    public void init();
}
