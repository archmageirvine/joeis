package irvine.oeis.a372;

/**
 * A372449 a(n) = A000523(A372444(n)); One less than the length of binary expansion of the n-th iterate of 27 with A371094.
 * A371094.
 * @author Gregory Morse
 */
public class A372449 extends CollatzExpansion27 {

  /** Construct the sequence. */
  public A372449() {
    super(Mode.LOG2);
  }
}
