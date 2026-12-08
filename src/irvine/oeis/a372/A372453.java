package irvine.oeis.a372;

/**
 * A372453 a(n) = A372443(n) - A086893(1+A372447(n)).
 * @author Gregory Morse
 */
public class A372453 extends CollatzExpansion27 {

  /** Construct the sequence. */
  public A372453() {
    super(Mode.REDUCED_DIFFERENCE);
  }
}
