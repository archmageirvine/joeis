package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A256106 Number of ways to write n as w + x + 2*y + 4*z, where w,x,y,z are hexagonal numbers with w &lt;= x.
 * @author Gregory Morse
 */
public class A256106 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A256106() {
    super(0,
      2,
      Functions.HEXAGONAL::z,
      k -> Functions.HEXAGONAL.z(k).multiply2(),
      k -> Functions.HEXAGONAL.z(k).multiply(4));
  }
}
