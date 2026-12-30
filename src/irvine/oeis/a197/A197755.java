package irvine.oeis.a197;

/**
 * A197755 Decimal expansion of least x&gt;0 satisfying f(x)=m/3, where m is the maximal value of f(x)=(cos(x))^2+(sin(3x))^2.
 * @author Gregory Morse
 */
public class A197755 extends A197589 {

  /** Construct the sequence. */
  public A197755() {
    super(0, 3, new A197588().getCR().divide(3), 8);
  }
}
