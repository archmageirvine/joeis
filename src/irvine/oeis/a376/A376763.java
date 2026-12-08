package irvine.oeis.a376;

/**
 * A376763 Length of n-th run of composite numbers in A376198.
 * @author Gregory Morse
 */
public class A376763 extends PrimeCompositeRuns {

  /** Construct the sequence. */
  public A376763() {
    super(Mode.NONPRIMES);
    // The initial nonprime run contains only 1, not a composite.
    super.next();
  }
}
