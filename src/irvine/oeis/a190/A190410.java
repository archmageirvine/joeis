package irvine.oeis.a190;

/**
 * A190410 Decimal expansion of sum of odd-numbered columns of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190410 extends A190404 {

  /** Construct the sequence. */
  public A190410() {
    super((i, j) -> (j & 1) == 1);
  }
}
