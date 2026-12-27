package irvine.oeis.a190;

/**
 * A190415 Decimal expansion of sum over lower triangular subarray of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190415 extends A190404 {

  /** Construct the sequence. */
  public A190415() {
    super((i, j) -> i > j);
  }
}
