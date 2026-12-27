package irvine.oeis.a224;

/**
 * A224222 a(0)=3; for n&gt;0, a(n) is the smallest prime q not already in the sequence such that the n-th prime p(n) divides a(n-1)+q. If no such prime q exists, the sequence terminates.
 * @author Georg Fischer, Gregory Morse
 */
public class A224222 extends A224221 {

  /** Construct the sequence. */
  public A224222() {
    super(false);
  }
}
