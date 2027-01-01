package irvine.oeis.a184;



/**
 * A184511 G.f. satisfies: A(x) = B(x*A(x)), where B(x) is the g.f. of A184509.
 * @author Gregory Morse
 */
public class A184511 extends A184507 {

  /** Construct the sequence. */
  public A184511() {
    super(new A184509(), false);
  }
}
