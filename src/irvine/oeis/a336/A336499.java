package irvine.oeis.a336;

/**
 * A336499 Irregular triangle read by rows where T(n,k) is the number of divisors of n! with distinct prime multiplicities and a total of k prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A336499 extends A336498 {

  /** Construct the sequence. */
  public A336499() {
    super(0, Source.FACTORIAL, true);
  }
}
