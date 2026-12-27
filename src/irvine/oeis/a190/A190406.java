package irvine.oeis.a190;

/**
 * A190406 Decimal expansion of Sum_{k&gt;=1} (1/2)^S(k-1), where S=A001844 (centered square numbers).
 * @author Gregory Morse
 */
public class A190406 extends A190404 {

  /** Construct the sequence. */
  public A190406() {
    super((i, j) -> i.equals(j));
  }
}
