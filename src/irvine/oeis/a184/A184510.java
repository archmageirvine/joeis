package irvine.oeis.a184;



/**
 * A184510 G.f. satisfies: A(x) = B(x/A(x)), where B(x) is the g.f. of A184509.
 * @author Gregory Morse
 */
public class A184510 extends A184507 {

  /** Construct the sequence. */
  public A184510() {
    super(new A184509(), true);
  }
}
