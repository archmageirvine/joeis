package irvine.oeis.a033;

/**
 * A033930 Base 10 digital convolution sequence.
 * @author Sean A. Irvine
 */
public class A033930 extends A033923 {

  /** Construct the sequence. */
  public A033930() {
    super(0);
  }

  @Override
  protected int base() {
    return 10;
  }
}
