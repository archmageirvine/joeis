package irvine.oeis.a190;

/**
 * A190409 Decimal expansion of sum of even-numbered rows of array G defined at A190404.
 * @author Gregory Morse
 */
public class A190409 extends A190404 {

  /** Construct the sequence. */
  public A190409() {
    super((i, j) -> (i & 1) == 0);
  }
}
