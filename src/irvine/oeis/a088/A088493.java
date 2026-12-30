package irvine.oeis.a088;

/**
 * A088493 a(n) = Sum_{k=1..8} floor(p(n, k)/p(n-1, k)), where p(n, k) = n!/( Product_{i=1..floor(n/2^k)} A004001(i) ).
 * @author Gregory Morse
 */
public class A088493 extends A088491 {

  /** Construct the sequence. */
  public A088493() {
    super(8);
  }
}
