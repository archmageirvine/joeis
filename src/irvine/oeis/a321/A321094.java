package irvine.oeis.a321;

/**
 * A321094 Decimal expansion of the constant z that satisfies: CF(4*z, n) = CF(z, n) + 21, for n &gt;= 0, where CF(z, n) denotes the n-th partial denominator in the continued fraction expansion of z.
 * @author Gregory Morse
 */
public class A321094 extends A321092 {

  /** Construct the sequence. */
  public A321094() {
    super(1, new A321093());
  }
}
