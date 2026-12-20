package irvine.oeis.a033;

/**
 * A033926 Base 6 digital convolution sequence.
 * @author Sean A. Irvine
 */
public class A033926 extends A033923 {

  @Override
  protected int base() {
    return 6;
  }

  /** Construct the sequence. */
  public A033926() {
    super(0);
  }
}
