package irvine.oeis.a321;

/**
 * A321098 Decimal expansion of the constant z that satisfies: CF(6*z, n) = CF(z, n) + 55, for n &gt;= 0, where CF(z, n) denotes the n-th partial denominator in the continued fraction expansion of z.
 * @author Gregory Morse
 */
public class A321098 extends A321092 {

  /** Construct the sequence. */
  public A321098() {
    super(0, new A321097());
  }
}
