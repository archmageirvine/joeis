package irvine.oeis.a378;

/**
 * A378012 a(n) = b(10*n+1), with the sequence {b(n)} having Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo 10; 10th column of A378007.
 * @author Gregory Morse
 */
public class A378012 extends A378008 {

  /** Construct the sequence. */
  public A378012() {
    super(10);
  }
}
