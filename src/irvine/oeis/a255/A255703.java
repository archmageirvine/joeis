package irvine.oeis.a255;

/**
 * A255703 Decimal expansion of the Plouffe sum S(5,4) = Sum_{n &gt;= 1} 1/(n^5*(exp(4*Pi*n)-1)).
 * @author Gregory Morse
 */
public class A255703 extends A255695 {

  /** Construct the sequence. */
  public A255703() {
    super(-5, 5, 4);
  }
}
