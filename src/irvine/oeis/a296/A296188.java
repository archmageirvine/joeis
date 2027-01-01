package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.a122.A122111;

/**
 * A296188 Number of normal semistandard Young tableaux whose shape is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A296188 extends A296560 {

  private final A122111 mConjugate = new A122111();

  @Override
  public Z next() {
    return get(mConjugate.next());
  }
}
