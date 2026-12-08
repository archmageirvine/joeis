package irvine.oeis.a372;

/**
 * A372454 a(n) = A372444(n) - A086893(1+A372449(n)).
 * @author Gregory Morse
 */
public class A372454 extends CollatzExpansion27 {

  /** Construct the sequence. */
  public A372454() {
    super(Mode.DIFFERENCE);
  }
}
