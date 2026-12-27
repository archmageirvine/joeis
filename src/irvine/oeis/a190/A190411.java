package irvine.oeis.a190;

/**
 * A190411 Decimal expansion of sum of even-numbered columns of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190411 extends A190404 {

  /** Construct the sequence. */
  public A190411() {
    super((i, j) -> (j & 1) == 0);
  }
}
