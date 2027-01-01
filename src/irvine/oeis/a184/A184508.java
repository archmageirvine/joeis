package irvine.oeis.a184;



/**
 * A184508 G.f. satisfies: A(x) = B(x*A(x)), where B(x) is the g.f. of A184506.
 * @author Gregory Morse
 */
public class A184508 extends A184507 {

  /** Construct the sequence. */
  public A184508() {
    super(new A184506(), false);
  }
}
