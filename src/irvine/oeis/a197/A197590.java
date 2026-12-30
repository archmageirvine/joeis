package irvine.oeis.a197;

/**
 * A197590 Decimal expansion of least x&gt;0 satisfying f(x)=m/2, where m is the maximal value of f(x)=(cos(x))^2+(sin(3x))^2.
 * @author Gregory Morse
 */
public class A197590 extends A197589 {

  /** Construct the sequence. */
  public A197590() {
    super(0, 3, new A197588().getCR().divide(2), 8);
  }
}
