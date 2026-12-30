package irvine.oeis.a197;

/**
 * A197760 Decimal expansion of least x&gt;0 satisfying f(x)=m/2, where m is the maximal value of f(x)=(cos(x))^2+(sin(4x))^2.
 * @author Gregory Morse
 */
public class A197760 extends A197589 {

  /** Construct the sequence. */
  public A197760() {
    super(0, 4, new A197759().getCR().divide(2), 6);
  }
}
