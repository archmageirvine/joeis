package irvine.oeis.a378;

/**
 * A378011 a(n) = b(9*n+1), with the sequence {b(n)} having Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo 9; 9th column of A378007.
 * @author Gregory Morse
 */
public class A378011 extends A378008 {

  /** Construct the sequence. */
  public A378011() {
    super(9);
  }
}
