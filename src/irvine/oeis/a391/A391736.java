package irvine.oeis.a391;

/**
 * A391736 Square array read by descending antidiagonals: A(n, k) is the value of quotient A048720(n,i)/i for the k-th odd number i which divides A048720(n,i), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391736 extends A391725 {

  /** Construct the sequence. */
  public A391736() {
    super(2, false, true);
  }
}
