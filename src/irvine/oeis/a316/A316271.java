package irvine.oeis.a316;

import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316271 FDH numbers of strict non-knapsack partitions.
 * @author Gregory Morse
 */
public class A316271 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316271() {
    super(p -> !A316402.knapsack(p));
  }
}
