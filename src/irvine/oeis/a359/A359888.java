package irvine.oeis.a359;

/**
 * A359888 Square array A(n, k), n, k &gt; 0, read by antidiagonals; A(n, k) is the denominator of the unique rational q such that for any m, floor(2^m/n) AND floor(2^m/k) = floor(q*2^m) (where AND denotes the bitwise AND operator); see A359887 for the numerators.
 * @author Gregory Morse
 */
public class A359888 extends A359887 {

  /** Construct the sequence. */
  public A359888() {
    super(true);
  }
}
