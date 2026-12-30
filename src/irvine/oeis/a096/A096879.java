package irvine.oeis.a096;

/**
 * A096879 a(1) = 1; for n &gt; 1: a(n) = least multiple m of n such that m is coprime to n+1 and the absolute difference of a(n) and a(n-1) is a prime distinct from all earlier such differences of consecutive terms.
 * @author Gregory Morse
 */
public class A096879 extends A096134 {

  /** Construct the sequence. */
  public A096879() {
    super(1);
  }
}
