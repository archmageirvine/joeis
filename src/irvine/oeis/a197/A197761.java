package irvine.oeis.a197;

/**
 * A197761 Decimal expansion of least x&gt;0 satisfying f(x)=m/3, where m is the maximal value of f(x)=(cos(x))^2+(sin(4x))^2.
 * @author Gregory Morse
 */
public class A197761 extends A197589 {

  /** Construct the sequence. */
  public A197761() {
    super(0, 4, new A197759().getCR().divide(3), 7);
  }
}
