package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A256855 Number of ordered ways to write n as x*(3*x-1)/2 + y*(3*y+1)/2 + z*(3*z+1), where x and y are nonnegative integers and z is an integer.
 * @author Gregory Morse
 */
public class A256855 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A256855() {
    super(0, Functions.PENTAGONAL::z, k -> Functions.PENTAGONAL.z(k.negate()), k -> Functions.PENTAGONAL.z(k.isEven() ? k.divide2().negate() : k.add(1).divide2()).multiply2());
  }
}
