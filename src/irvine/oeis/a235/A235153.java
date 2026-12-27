package irvine.oeis.a235;

/**
 * A235153 Let x(1)x(2)...x(q) the decimal expansion of the numbers k having exactly q distinct prime divisors p(1) &lt; p(2) &lt; ... &lt; p(q). Sequence lists the numbers k such that p(1)/x(q) + p(2)/x(q-1)+ ... + p(q)/x(1) is an integer.
 * @author Georg Fischer, Gregory Morse
 */
public class A235153 extends A235152 {

  /** Construct the sequence. */
  public A235153() {
    super(true);
  }
}
