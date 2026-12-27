package irvine.oeis.a190;

/**
 * A190407 Decimal expansion of Sum_{k&gt;=1} (1/2)^A058331(k); based on a diagonal of the natural number array, A000027.
 * @author Gregory Morse
 */
public class A190407 extends A190404 {

  /** Construct the sequence. */
  public A190407() {
    super((i, j) -> i == j + 1);
  }
}
