package irvine.oeis.a381;

/**
 * A381452 Number of multisets that can be obtained by partitioning the prime indices of n into a set of multisets and taking their sums.
 * @author Gregory Morse
 */
public class A381452 extends A381078 {

  /** Construct the sequence. */
  public A381452() {
    super(d -> true, true, Sums.ANY, false);
  }
}
