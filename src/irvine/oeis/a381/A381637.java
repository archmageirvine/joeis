package irvine.oeis.a381;

/**
 * A381637 Number of multisets that can be obtained by taking the sum of each block of a multiset partition of the prime indices of n into blocks with distinct sums.
 * @author Gregory Morse
 */
public class A381637 extends A381078 {

  /** Construct the sequence. */
  public A381637() {
    super(d -> true, false, Sums.DISTINCT, false);
  }
}
