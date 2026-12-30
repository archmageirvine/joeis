package irvine.oeis.a129;

/**
 * A129662 Numerators of the Pierce partial sums for L(3, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129662 extends A129660 {

  /** Construct the sequence. */
  public A129662() {
    super(new A129410(), true, true, true);
  }
}
