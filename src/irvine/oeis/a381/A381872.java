package irvine.oeis.a381;

/**
 * A381872 Number of multisets that can be obtained by taking the sum of each block of a multiset partition of the prime indices of n into blocks having a common sum.
 * @author Gregory Morse
 */
public class A381872 extends A381078 {

  /** Construct the sequence. */
  public A381872() {
    super(d -> true, false, Sums.EQUAL, false);
  }
}
