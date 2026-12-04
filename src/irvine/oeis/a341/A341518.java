package irvine.oeis.a341;

import java.util.Collections;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A341518 Numbers k such that the primorial base representation of their arithmetic derivative does not contain digits larger than 1.
 * digits larger than 1.
 * @author Gregory Morse
 */
public class A341518 extends FilterSequence {

  /** Construct the sequence. */
  public A341518() {
    super(1, new A001477(), n -> Collections.max(PrimorialBase.primorialBaseList(Functions.ARD.z(n))).compareTo(Z.ONE) <= 0);
  }
}
