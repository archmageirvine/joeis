package irvine.oeis.a190;

/**
 * A190412 Decimal expansion of sum over upper triangular subarray of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190412 extends A190404 {

  /** Construct the sequence. */
  public A190412() {
    super((i, j) -> i <= j);
  }
}
