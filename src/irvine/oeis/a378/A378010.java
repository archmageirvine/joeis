package irvine.oeis.a378;

/**
 * A378010 a(n) = b(8*n+1), with the sequence {b(n)} having Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo 8; 8th column of A378007.
 * @author Gregory Morse
 */
public class A378010 extends A378008 {

  /** Construct the sequence. */
  public A378010() {
    super(8);
  }
}
