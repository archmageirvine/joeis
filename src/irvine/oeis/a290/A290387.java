package irvine.oeis.a290;

/**
 * A290387 Increasing sequence where a(n) is the smallest integer not yet in the sequence with no digits shared with the term a(n-2), no repeated digits, and no 0-digit allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A290387 extends A290386 {

  /** Construct the sequence. */
  public A290387() {
    super(false, true);
  }
}
