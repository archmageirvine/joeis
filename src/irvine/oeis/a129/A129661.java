package irvine.oeis.a129;

/**
 * A129661 Denominators of the Engel partial sums for L(3, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129661 extends A129660 {

  /** Construct the sequence. */
  public A129661() {
    super(new A129409(), true, false, false);
  }
}
