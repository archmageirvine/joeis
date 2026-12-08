package irvine.oeis.a372;

/**
 * A372443 The n-th iterate of 27 with Reduced Collatz-function R, which gives the odd part of 3n+1.
 * @author Gregory Morse
 */
public class A372443 extends CollatzExpansion27 {

  /** Construct the sequence. */
  public A372443() {
    super(Mode.REDUCED);
  }
}
