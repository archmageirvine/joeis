package irvine.oeis.a391;

/**
 * A391926 Square array read by descending antidiagonals: find the k-th natural number i that satisfies i*n = A048720(i,m) for some m, then A(n, k) = m. Here A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391926 extends A391725 {

  /** Construct the sequence. */
  public A391926() {
    super(1, true, true);
  }
}
