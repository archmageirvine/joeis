package irvine.oeis.a391;

/**
 * A391735 Square array read by descending antidiagonals: A(n, k) is the k-th odd number i such that i divides A048720(n,i), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391735 extends A391725 {

  /** Construct the sequence. */
  public A391735() {
    super(2, false, false);
  }
}
