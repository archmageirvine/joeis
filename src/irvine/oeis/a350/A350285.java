package irvine.oeis.a350;

/**
 * A350285 a(n) is the least d &gt; 0 such that A010060(n) = A010060(n - i*d) for i = 0..A350226(n)-1 (A010060 corresponds to the Thue-Morse sequence).
 * @author Gregory Morse
 */
public class A350285 extends A350226 {

  /** Construct the sequence. */
  public A350285() {
    super(true);
  }
}
