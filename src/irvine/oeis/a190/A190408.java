package irvine.oeis.a190;

/**
 * A190408 Decimal expansion of sum of odd-numbered rows of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190408 extends A190404 {

  /** Construct the sequence. */
  public A190408() {
    super((i, j) -> (i & 1) == 1);
  }
}
