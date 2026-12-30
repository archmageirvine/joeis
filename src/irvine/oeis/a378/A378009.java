package irvine.oeis.a378;

/**
 * A378009 a(n) = b(7*n+1), with the sequence {b(n)} having Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo 7; 7th column of A378007.
 * @author Gregory Morse
 */
public class A378009 extends A378008 {

  /** Construct the sequence. */
  public A378009() {
    super(7);
  }
}
