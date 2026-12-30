package irvine.oeis.a129;

/**
 * A129664 Numerators of the greedy Egyptian partial sums for L(3, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129664 extends A129660 {

  /** Construct the sequence. */
  public A129664() {
    super(new A129411(), false, false, true);
  }
}
