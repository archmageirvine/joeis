package irvine.oeis.a290;

/**
 * A290388 Increasing sequence where a(n) is the smallest integer not yet in the sequence with no digits shared with the terms a(n-1) and a(n-2), no repeated digits, and no 0-digit allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A290388 extends A290386 {

  /** Construct the sequence. */
  public A290388() {
    super(true, true);
  }
}
