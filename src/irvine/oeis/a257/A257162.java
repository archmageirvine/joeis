package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A257162 Number of ordered ways to write n as floor(x/5) + floor(y/6) + floor(z/7), where x is a pentagonal number, y is a hexagonal number and z is a heptagonal number.
 * @author Gregory Morse
 */
public class A257162 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A257162() {
    super(0,
      k -> Functions.PENTAGONAL.z(k).divide(5),
      k -> Functions.HEXAGONAL.z(k).divide(6),
      k -> k.multiply(k.multiply(5).subtract(3)).divide(14));
  }
}
