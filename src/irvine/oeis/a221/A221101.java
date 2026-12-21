package irvine.oeis.a221;

/**
 * A221101 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(n*x))^n/n!.
 * @author Gregory Morse
 */
public class A221101 extends A221100 {

  /** Construct the sequence. */
  public A221101() {
    super(false);
  }
}
