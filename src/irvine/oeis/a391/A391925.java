package irvine.oeis.a391;

/**
 * A391925 Square array read by descending antidiagonals: A(n, k) is the k-th natural number i that satisfies i*n = A048720(i,m) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391925 extends A391725 {

  /** Construct the sequence. */
  public A391925() {
    super(1, true, false);
  }
}
