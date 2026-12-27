package irvine.oeis.a321;

/**
 * A321096 Decimal expansion of the constant z that satisfies: CF(5*z, n) = CF(z, n) + 36, for n &gt;= 0, where CF(z, n) denotes the n-th partial denominator in the continued fraction expansion of z.
 * @author Gregory Morse
 */
public class A321096 extends A321092 {

  /** Construct the sequence. */
  public A321096() {
    super(1, new A321095());
  }
}
