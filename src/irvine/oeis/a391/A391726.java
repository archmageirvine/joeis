package irvine.oeis.a391;

/**
 * A391726 Square array read by descending antidiagonals: find the k-th odd number i that satisfies i*n = A048720(i,m) for some m, then A(n, k) = m. Here A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391726 extends A391725 {

  /** Construct the sequence. */
  public A391726() {
    super(2, true, true);
  }
}
