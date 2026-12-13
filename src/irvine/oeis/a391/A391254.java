package irvine.oeis.a391;

/**
 * A391254 Semiprimes k = p*q such that neither k = A048720(p,x) nor k = A048720(q,x) for any x, where A048720 is the carryless binary multiplication.
 * @author Gregory Morse
 */
public class A391254 extends A391253 {

  /** Construct the sequence. */
  public A391254() {
    super(2, 2, Test.NEITHER);
  }
}
