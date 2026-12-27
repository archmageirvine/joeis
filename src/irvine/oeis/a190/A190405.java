package irvine.oeis.a190;

/**
 * A190405 Decimal expansion of Sum_{k&gt;=1} (1/2)^T(k), where T=A000217 (triangular numbers); based on column 1 of the natural number array, A000027.
 * @author Gregory Morse
 */
public class A190405 extends A190404 {

  /** Construct the sequence. */
  public A190405() {
    super((i, j) -> j == 1);
  }
}
